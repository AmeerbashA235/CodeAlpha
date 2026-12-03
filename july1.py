def ameer(n):
    max=[]
    sum=0
    for i in n:
        sum.append(i)
        if sum > max:
            max=sum
        elif sum < 0:
            sum = 0
            return max
            