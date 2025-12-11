
# NUMEROS PRIMOS

def descomponer (n):
    for i in range(2,n+1):
        while n % i == 0:
            print(i)
            n=n/i
    return n
a=int(input("Ingrese el número que va a descomponer"))
print(descomponer(a))