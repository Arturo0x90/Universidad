.data
.align 4
ARRAY:
.word 4,5,6,7
.word 4,5,6,7
.word 4,5,6,7
.word 4,5,6,7
elpepe: .asciiz "\n"
.text
j main

retornarelemento: #Fila Columna tamfila direccionarray -> $a0, $a1, $a2, $a3
mul $t1, $a0, $a2
add $t2, $a1, $t1 ##Elemento = mul(fila, tamfila) + col
mul $t2, $t2, 4
add $t2, $t2, $a3
lw $v0, ($t2) #Devolver el numero ya resuelto
jr $ra

sumarfila: #$a0 -> fila $a1->tamfila $a2 -> tamcolumna $a3-> direccion
#$t5 -> fila $t6 -> columna
#$t7 acumulador
add $t6, $zero, $zero #reset t6
add $t7, $zero, $zero #reset t7
sw $ra, -4($sp) #Guardar return en el stack
move $t3, $a2
move $a2, $a1 #mover a su parametro correspondiente tamfila
bucle:
move $a1, $t6
jal retornarelemento
add $t7, $t7, $v0
addi $t6, $t6, 1
bne $t6, $t3, bucle
move $v0, $t7
lw $ra, -4($sp)
jr $ra

sumarcolumna: #$a0 -> tamcolumna $a1->columna $a2 -> tamfila $a3-> direccion
add $t6, $zero, $zero #reset t6
add $t7, $zero, $zero #reset t7
sw $ra, -4($sp) #Guardar return en el stack
move $t3, $a0
bucle2:
move $a0, $t6 #en t6, numero de fila
jal retornarelemento
add $t7, $t7, $v0 #acumulador
addi $t6, $t6, 1
bne $t6, $t3, bucle2
move $v0, $t7
lw $ra, -4($sp)
jr $ra

sumartodos: #tamaño filas, tamaño columnas, direccion
add $s2, $zero, $zero
sw $ra, -4($sp) #Guardar return en el stack
addi $sp, $sp, -4
move $a3, $a2 
move $a2, $a1
move $s4, $a0
move $a1, $a0
bucle3:
move $a0, $s2
jal sumarfila
add $s5, $s5, $v0
addi $s2, $s2, 1
bne $s2, $s4, bucle3

move $v0, $s5
lw $ra, ($sp)
addi $sp, $sp, 4
jr $ra

main:
#Prueba retornarelemento
li $a0, 2
li $a1, 3
li $a2, 4
la $a3, ARRAY
jal retornarelemento
move $a0, $v0
li $v0, 1
syscall

li $a0, 0
li $a1, 4
li $a2, 4
la $a3, ARRAY
jal sumarfila

li $a0, 4
li $a1, 0
li $a2, 4
la $a3, ARRAY
jal sumarcolumna

li $v0, 4
la $a0, elpepe
syscall


li $v0, 4
la $a0, elpepe
syscall

li $a0, 4
li $a1, 4
la $a2, ARRAY
jal sumartodos

move $a0, $v0
li $v0, 1
syscall