Function alphagadgetupdate%(arg0.alphagadget, arg1%)
    Local local0%
    Local local2%
    Local local4#
    Local local5%
    Local local6$
    Local local7%
    Local local8%
    Local local9%
    If (arg1 = $01) Then
        If (arg0\Field3 = $00) Then
            entitycolor(arg0\Field17[$00], (Float arg0\Field15[$00]\Field2), (Float arg0\Field15[$00]\Field3), (Float arg0\Field15[$00]\Field4))
            entityalpha(arg0\Field17[$00], arg0\Field16[$00])
            entityblend(arg0\Field17[$00], arg0\Field15[$00]\Field9)
        Else
            For local0 = $00 To $02 Step $01
                entitycolor(arg0\Field17[local0], (Float arg0\Field15[local0]\Field2), (Float arg0\Field15[local0]\Field3), (Float arg0\Field15[local0]\Field4))
                entityalpha(arg0\Field17[local0], arg0\Field16[local0])
                entityblend(arg0\Field17[local0], arg0\Field15[local0]\Field9)
            Next
        EndIf
        If (arg0\Field21 <> $00) Then
            freeentity(arg0\Field21)
            arg0\Field21 = $00
        EndIf
        If (arg0\Field25 <> "") Then
            Select arg0\Field26
                Case $00
                    arg0\Field21 = alphafonttext(arg0, (arg0\Field4 + (arg0\Field6 Sar $01)), (arg0\Field5 + (arg0\Field7 Sar $01)), arg0\Field25, arg0\Field15[$00]\Field12, $01, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                Case $01
                    local2 = (Int ((Float (arg0\Field15[$00]\Field20 * len(arg0\Field25))) * arg0\Field15[$00]\Field18))
                    arg0\Field21 = alphafonttext(arg0, (arg0\Field4 - local2), (arg0\Field5 + (arg0\Field7 Sar $01)), arg0\Field25, arg0\Field15[$00]\Field12, $00, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                Case $02
                    arg0\Field21 = alphafonttext(arg0, (arg0\Field4 + (arg0\Field6 Sar $01)), (Int ((Float arg0\Field5) - ((Float arg0\Field15[$00]\Field21) * arg0\Field15[$00]\Field19))), arg0\Field25, arg0\Field15[$00]\Field12, $01, $00, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                Case $03
                    arg0\Field21 = alphafonttext(arg0, (arg0\Field4 + arg0\Field6), (arg0\Field5 + (arg0\Field7 Sar $01)), arg0\Field25, arg0\Field15[$00]\Field12, $00, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                Case $04
                    arg0\Field21 = alphafonttext(arg0, (arg0\Field4 + (arg0\Field6 Sar $01)), (arg0\Field5 + arg0\Field7), arg0\Field25, arg0\Field15[$00]\Field12, $01, $00, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
            End Select
            entitycolor(arg0\Field21, (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
            entityalpha(arg0\Field21, arg0\Field20)
            entityblend(arg0\Field21, arg0\Field15[arg0\Field12]\Field17)
        EndIf
    Else
        Select arg0\Field3
            Case $02,$03,$04
                If (arg0\Field29[$00] <> $00) Then
                    freeentity(arg0\Field29[$00])
                EndIf
                arg0\Field29[$00] = alphafonttextclip(arg0, arg0\Field4, arg0\Field5, arg0\Field6, arg0\Field7, (arg0\Field4 - arg0\Field32), (arg0\Field5 + (arg0\Field7 Sar $01)), arg0\Field30[$00], arg0\Field15[$00]\Field12, $00, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                entitycolor(arg0\Field29[$00], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                entityalpha(arg0\Field29[$00], arg0\Field20)
                entityblend(arg0\Field29[$00], arg0\Field15[arg0\Field12]\Field17)
                local4 = ((Float arg0\Field15[$00]\Field20) * arg0\Field15[$00]\Field18)
                local5 = (Int (((Float arg0\Field31[$00]) * local4) - (Float arg0\Field32)))
                If (((local5 >= $00) And ((Float local5) <= ((Float arg0\Field6) - local4))) <> 0) Then
                    entityalpha(arg0\Field29[$01], arg0\Field19[$00])
                    positionentity(arg0\Field29[$01], (Float ((arg0\Field4 + local5) - (local2 Sar $01))), ((Float (arg0\Field5 + (arg0\Field7 Sar $01))) - (((Float arg0\Field15[$00]\Field21) * arg0\Field15[$00]\Field19) / 2.0)), 0.0, $00)
                Else
                    positionentity(arg0\Field29[$01], (- local4), (- ((Float arg0\Field15[$00]\Field21) * arg0\Field15[$00]\Field19)), 0.0, $00)
                    entityalpha(arg0\Field29[$01], 0.0)
                EndIf
            Case $06
                If (arg0\Field12 <> $02) Then
                    local6 = alphagettext(arg0\Field30[$01], (Int arg0\Field30[$00]))
                    If (arg0\Field29[$02] <> $00) Then
                        freeentity(arg0\Field29[$02])
                        arg0\Field29[$02] = $00
                    EndIf
                    arg0\Field29[$02] = alphafonttextclip(arg0, arg0\Field4, arg0\Field5, arg0\Field6, arg0\Field7, (arg0\Field4 + (arg0\Field6 Sar $01)), (arg0\Field5 + (arg0\Field7 Sar $01)), local6, arg0\Field15[$00]\Field12, $01, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                    entitycolor(arg0\Field29[$02], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                    entityalpha(arg0\Field29[$02], arg0\Field20)
                    entityblend(arg0\Field29[$02], arg0\Field15[arg0\Field12]\Field17)
                Else
                    local6 = arg0\Field30[$01]
                    If (arg0\Field29[$02] <> $00) Then
                        freeentity(arg0\Field29[$02])
                        arg0\Field29[$02] = $00
                    EndIf
                    arg0\Field29[$02] = alphafonttextlines(arg0, (arg0\Field4 + (arg0\Field6 Sar $01)), (arg0\Field5 + (arg0\Field31[$03] Sar $01)), local6, arg0\Field15[$00]\Field12, $01, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                    entitycolor(arg0\Field29[$02], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                    entityalpha(arg0\Field29[$02], arg0\Field20)
                    entityblend(arg0\Field29[$02], arg0\Field15[arg0\Field12]\Field17)
                EndIf
            Case $07
                local6 = alphagettext(arg0\Field30[$01], (Int arg0\Field30[$00]))
                If (arg0\Field29[$00] <> $00) Then
                    freeentity(arg0\Field29[$00])
                EndIf
                arg0\Field29[$00] = alphafonttextclip(arg0, arg0\Field4, arg0\Field5, arg0\Field6, arg0\Field7, (arg0\Field4 + (arg0\Field6 Sar $01)), (arg0\Field5 + (arg0\Field7 Sar $01)), local6, arg0\Field15[$00]\Field12, $01, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                entitycolor(arg0\Field29[$00], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                entityalpha(arg0\Field29[$00], arg0\Field20)
                entityblend(arg0\Field29[$00], arg0\Field15[arg0\Field12]\Field17)
            Case $0C
                local6 = arg0\Field30[$01]
                If (arg0\Field29[$01] <> $00) Then
                    freeentity(arg0\Field29[$01])
                EndIf
                If (arg0\Field31[$03] = $00) Then
                    arg0\Field29[$01] = alphafonttextlinesclip(arg0, arg0\Field4, arg0\Field5, arg0\Field6, arg0\Field7, (arg0\Field4 + (arg0\Field6 Sar $01)), (arg0\Field5 - arg0\Field33), local6, arg0\Field15[$00]\Field12, $01, $00, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                Else
                    arg0\Field29[$01] = alphafonttextlinesclip(arg0, arg0\Field4, arg0\Field5, (Int ((Float arg0\Field6) * 0.9)), arg0\Field7, (Int ((((Float arg0\Field6) * 0.9) / 2.0) + (Float arg0\Field4))), (arg0\Field5 - arg0\Field33), local6, arg0\Field15[$00]\Field12, $01, $00, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                EndIf
                entitycolor(arg0\Field29[$01], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                entityalpha(arg0\Field29[$01], arg0\Field20)
                entityblend(arg0\Field29[$01], arg0\Field15[arg0\Field12]\Field17)
                local7 = (Int (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
                local8 = (Int arg0\Field30[$00])
                local9 = ((arg0\Field5 + (local8 * local7)) - arg0\Field33)
                If (((local9 < arg0\Field5) Or (local9 > (((arg0\Field5 + arg0\Field7) - local7) + $01))) <> 0) Then
                    arg0\Field31[$02] = $01
                Else
                    arg0\Field31[$02] = $00
                EndIf
        End Select
    EndIf
    alphagadgetupdateorder($FFFFFFFE)
    Return $00
End Function
