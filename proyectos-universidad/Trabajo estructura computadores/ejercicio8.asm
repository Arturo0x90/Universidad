.data
nuevalinea: .asciiz "\n"
pregunta: .asciiz "\nDime el numerin de grande que quieres el array :) : "
direccionarray: .space 4
input: .asciiz "\nEnter a number: "
sumajejeje: .asciiz "\nTU SUMA COMPAÑERO ES: "
.text
j main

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


main:


li $v0, 4
la $a0, pregunta #Imprime pregunta
syscall

li $v0, 5
syscall
move $t0, $v0

li $v0, 9
mul $a0, $t0, 4  #cargar el numero al argumento de malloc
syscall #MALLOC(SIZEOF(STRUCTURA)*TAMAÑO)


move $t1, $v0
sw $t1, direccionarray
li $t2, 0

bucle:
    li $v0, 4
    la $a0, input
    syscall

    li $v0, 5
    syscall
    add $s6, $v0, $s6

    move $a1, $t5
    move $a0, $t1
    move $a2, $v0
    jal metervector

    addiu $t5, $t5, 4
    addiu $t2, $t2, 1


    bne $t2, $t0, bucle

move $a0, $t1
move $a1, $t0
jal mostrarvector
move $a0, $s6
jal sumaelementos
   

li $v0, 10
syscall
