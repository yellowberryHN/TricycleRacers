; world light info
.DATA_00000000
; world 0
Data $60, $60, $60 ; ambient color
Data $FF, $FF, $FF ; light color
Data $00 ; "cycle light alpha"

; world 1
Data $60, $60, $60
Data $FF, $FF, $FF
Data $00

; world 2
Data $30, $30, $30
Data $C4, $C4, $C4
Data $00

; world 3
Data $20, $20, $20
Data $4B, $4B, $4B
Data 0.8

; world 4
Data $64, $64, $64
Data $FF, $FF, $FF
Data $00

; world 5
Data $64, $64, $64
Data $70, $70, $70
Data $00

; world 6
Data $32, $32, $32
Data $00, $00, $00
Data $01

; world 7
Data $30, $30, $30
Data $C4, $C4, $C4
Data $00

; player colors
.DATA_000001C0
Data $FF, $00, $00
Data $FF, $FF, $00
Data $00, $C8, $00
Data $00, $00, $FF
Data $FF, $00, $FF
Data $00, $FF, $FF
Data $FF, $80, $00
Data $8C, $8C, $8C
Data $A2, $83, $40
Data $A6, $A3, $CF
Data $10, $10, $10

; light positions?
.DATA_000002B0
Data $00, $03, 1.1, $19
Data $00, 2.4, $00, $19
Data $00, 2.3, 0.2, $19
Data $00, 1.5, $00, $19