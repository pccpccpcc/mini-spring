#!/usr/bin/env python3
import sys
import os

changed_files = os.popen("git diff --name-only --cached").read()

if "pom.xml" in changed_files:
    print("❌ 不允许 AI 修改 pom.xml")
    sys.exit(1)

sys.exit(0)