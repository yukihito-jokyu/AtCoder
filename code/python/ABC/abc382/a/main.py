#!/usr/bin/env python3
N, D = map(int, input().split())
S = input()

ans = 0

for s in S:
    if s == ".":
        ans += 1

print(ans+D)