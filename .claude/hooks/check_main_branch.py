#!/usr/bin/env python3
import subprocess
import sys

branch = subprocess.check_output(
    ["git", "rev-parse", "--abbrev-ref", "HEAD"]
).decode().strip()

if branch == "main":
    print("❌ 禁止在 main 分支上修改代码，请创建 feature 分支")
    sys.exit(1)

sys.exit(0)