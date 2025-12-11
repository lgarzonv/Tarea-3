
# Combinación y permutación
def factorial(n):
    resultado = 1
    for i in range (1,n+1):
        resultado = resultado * i
    return resultado
n=int(input("Ingrese n "))
k=int(input("Ingrese k "))
permut=(factorial(n))/factorial(n-k)
combi=(factorial(n))/(factorial(k)*factorial(n-k))
print("Combinación C(n,k) =", combi)
print("Permutación P(n,k) =", permut)

