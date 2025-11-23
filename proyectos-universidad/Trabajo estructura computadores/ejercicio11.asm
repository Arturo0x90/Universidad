.text 

main:
    
    li $v0,4
    la $a0,msg
    syscall
    
    li $v0, 4          
    la $a0, menu       
    syscall
    
    li $v0, 5         
    syscall
    move $t0, $v0      
    
    beq $t0, 1, opcion_1
    beq $t0, 2, opcion_2
    beq $t0, 3, opcion_3
    beq $t0, 4, opcion_4
    beq $t0, 5, salir
    
    j main


opcion_1:
    
    li $v0, 1         
    move $a0, $t0
    syscall
    j fin_program

opcion_2:

    l.s $f12,flotete
    li $v0,2
    syscall
    j fin_program

opcion_3:

    l.d $f12, doublete  
    li $v0,3
    syscall
    j fin_program

opcion_4:
    # Leer una cadena 
    li $v0, 8        
    la $a0, buffer     
    li $a1, 256      
    syscall

    # Imprimir la cadena
    li $v0, 4         
    la $a0, buffer     
    syscall
    j fin_program

fin_program:
   j main
   
salir:
    li $v0, 10         
    syscall

.data
.align 2
doublete: .double 4.547
.align 2
flotete: .float 4.5
menu: .asciiz "\nMenú de llamadas al sistema:\n1. Imprimir entero\n2. Imprimir float\n3. Imprimir double float\n4. Introducir y imprimir cadena\n"
.align 2
buffer: .space 256  
.align 2
msg: .asciiz "\nintroduce una opcion:\n" 