.globl metervector
.globl mostrarvector
.globl imprimirbuclecitodemiamor
.globl sumaelementos
metervector: #SE PODIA HABER LLAMADO A LA SYSCALL DESDE LA FUNCION PEROOOO MOLA ASI.
#$a0 -> Direccion del array $a1 -> 4*Contador $a2 -> num introducido
add $t6, $a0, $a1
sw $a2, ($t6)
jr $ra

mostrarvector:
#$a0 -> Direccion del array $a1 -> num max
    add $t2, $zero, $zero #Reseteo t2 por si las moscas
    move $t7, $a0
imprimirbuclecitodemiamor:
    lw $a0, ($t7)
    li $v0, 1
    syscall
    li $v0, 4
    la $a0, nuevalinea
    syscall
    addi $t7, $t7, 4
    addi $t2, $t2, 1


    bne $t2, $a1, imprimirbuclecitodemiamor
jr $ra

sumaelementos: #en a0 esta la suma de los elementos
    li $v0, 4
    la $a0, sumajejeje
    syscall
    move $a0, $s6
    li $v0, 1
    syscall
jr $ra

