Function alphagadgetupdateorder%(arg0%)
    Local local0.alphagadget
    For local0 = Each alphagadget
        If (local0\Field17[$00] <> $00) Then
            If (local0\Field3 = $00) Then
                entityorder(local0\Field17[$00], arg0)
                arg0 = (arg0 - $01)
            Else
                entityorder(local0\Field17[$00], arg0)
                arg0 = (arg0 - $01)
                entityorder(local0\Field17[$01], arg0)
                arg0 = (arg0 - $01)
                entityorder(local0\Field17[$02], arg0)
                arg0 = (arg0 - $01)
            EndIf
            If (local0\Field21 <> $00) Then
                entityorder(local0\Field21, arg0)
                arg0 = (arg0 - $01)
            EndIf
            Select local0\Field3
                Case $02,$03,$04
                    entityorder(local0\Field29[$00], arg0)
                    arg0 = (arg0 - $01)
                    entityorder(local0\Field29[$01], arg0)
                    arg0 = (arg0 - $01)
                Case $06
                    entityorder(local0\Field29[$00], arg0)
                    arg0 = (arg0 - $01)
                    entityorder(local0\Field29[$02], arg0)
                    arg0 = (arg0 - $01)
                    entityorder(local0\Field29[$01], arg0)
                    arg0 = (arg0 - $01)
                Case $07
                    entityorder(local0\Field29[$00], arg0)
                    arg0 = (arg0 - $01)
                Case $08,$09,$0A
                    entityorder(local0\Field29[$00], arg0)
                    arg0 = (arg0 - $01)
                Case $0B
                    entityorder(local0\Field29[$00], arg0)
                    arg0 = (arg0 - $01)
                    entityorder(local0\Field29[$01], arg0)
                    arg0 = (arg0 - $01)
                Case $0C
                    entityorder(local0\Field29[$01], arg0)
                    arg0 = (arg0 - $01)
                    entityorder(local0\Field29[$00], arg0)
                    arg0 = (arg0 - $01)
                    If (local0\Field31[$03] = $01) Then
                        entityorder(local0\Field29[$02], arg0)
                        arg0 = (arg0 - $01)
                        entityorder(local0\Field29[$03], arg0)
                        arg0 = (arg0 - $01)
                    EndIf
            End Select
        EndIf
    Next
    alphaorder = arg0
    If (alphamousepointer <> $00) Then
        entityorder(alphamousepointer, (arg0 - $0A))
    EndIf
    Return $00
End Function
