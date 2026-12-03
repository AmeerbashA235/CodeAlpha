n = 5

for i in range(n):
    # spaces
    print(" " * (n - i - 1), end="")

    # values
    for j in range(i + 1):
        if j == 0 or j == i:
            print("1 ", end="")
        else:
            print("  ", end="")
    print()