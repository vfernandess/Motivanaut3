#!/usr/bin/env python3
"""
Encrypts app/src/main/assets/motivanaut.db using SQLCipher.

Reads SQLCIPHER_PASSPHRASE from .env, backs up the original DB, then
produces an encrypted replacement using the sqlcipher CLI.

Prerequisite: brew install sqlcipher
"""

import os
import shutil
import subprocess
import sys
import tempfile


def parse_dotenv(path):
    env = {}
    try:
        with open(path) as f:
            for line in f:
                line = line.strip()
                if line and not line.startswith('#') and '=' in line:
                    key, _, value = line.partition('=')
                    env[key.strip()] = value.strip()
    except FileNotFoundError:
        print(f"error: .env file not found at {path}")
        print("error: Copy .env.example to .env and fill in your secrets")
        sys.exit(1)
    return env


def check_sqlcipher():
    if shutil.which('sqlcipher') is None:
        print("error: sqlcipher CLI not found")
        print("error: Install it with:  brew install sqlcipher")
        sys.exit(1)


def main():
    script_dir = os.path.dirname(os.path.abspath(__file__))
    project_root = os.path.dirname(script_dir)

    env_path = os.path.join(project_root, '.env')
    db_path = os.path.join(project_root, 'app', 'src', 'main', 'assets', 'motivanaut.db')
    bak_path = db_path + '.bak'

    # Validate inputs
    check_sqlcipher()

    env = parse_dotenv(env_path)
    passphrase = env.get('SQLCIPHER_PASSPHRASE', '')
    if not passphrase or passphrase.startswith('your_'):
        print("error: SQLCIPHER_PASSPHRASE is not set in .env")
        sys.exit(1)

    if not os.path.exists(db_path):
        print(f"error: database not found at {db_path}")
        sys.exit(1)

    original_size = os.path.getsize(db_path)

    # Backup original (skip if already backed up)
    if not os.path.exists(bak_path):
        shutil.copy2(db_path, bak_path)
        print(f"backup  → {bak_path}")
    else:
        print(f"backup already exists, skipping: {bak_path}")

    # Encrypt into a temp file, then replace the original
    with tempfile.NamedTemporaryFile(suffix='.db', delete=False) as tmp:
        encrypted_path = tmp.name

    try:
        commands = (
            f"ATTACH DATABASE '{encrypted_path}' AS encrypted KEY '{passphrase}';"
            "SELECT sqlcipher_export('encrypted');"
            "DETACH DATABASE encrypted;"
        )
        result = subprocess.run(
            ['sqlcipher', db_path, commands],
            capture_output=True,
            text=True,
        )
        if result.returncode != 0:
            print("error: sqlcipher failed:")
            print(result.stderr)
            sys.exit(1)

        encrypted_size = os.path.getsize(encrypted_path)
        shutil.move(encrypted_path, db_path)

    except Exception as e:
        if os.path.exists(encrypted_path):
            os.unlink(encrypted_path)
        raise e

    print(f"encrypted → {db_path}")
    print(f"size: {original_size:,} bytes → {encrypted_size:,} bytes")
    print("done")


if __name__ == '__main__':
    main()
