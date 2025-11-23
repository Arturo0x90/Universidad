.data
nuevalinea: .asciiz "\n"
pregunta: .asciiz "\nDime el numerin de grande que quieres el array :) : "
direccionarray: .space 4
input: .asciiz "\nEnter a number: "
sumajejeje: .asciiz "\nTU SUMA COMPAÑERO ES: "
.text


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

    sw $v0, ($t1)

    addiu $t1, $t1, 4
    addiu $t2, $t2, 1


    bne $t2, $t0, bucle


lw $t1, direccionarray
li $t2, 0

imprimirbuclecitodemiamor:

    lw $a0, ($t1)
    li $v0, 1
    syscall
    li $v0, 4
    la $a0, nuevalinea
    syscall
    addiu $t1, $t1, 4
    addiu $t2, $t2, 1


    bne $t2, $t0, imprimirbuclecitodemiamor

    li $v0, 4
    la $a0, sumajejeje
    syscall
    
    li $v0, 1
    move $a0, $s6
    syscall
        

    li $v0, 10
    syscall