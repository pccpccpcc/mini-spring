#!/usr/bin/env python3
import os
import sys

for root, _, files in os.walk("src/main/java"):
    for file in files:
        if file.endswith(".java"):
            path = os.path.join(root, file)
            with open(path, "r", encoding="utf-8") as f:
                if "System.out.println" in f.read():
                    print(f"❌ {path} 使用了 System.out.println")
                    sys.exit(1)

sys.exit(0)