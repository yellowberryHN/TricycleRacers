Function alphasetvalue%(arg0$, arg1$, arg2$)
    Local local0.alphagadget
    Local local2%
    Local local3%
    Local local4%
    Local local5#
    Local local6#
    For local0 = Each alphagadget
        If (local0\Field2 = arg0) Then
            local0\Field30[$00] = arg1
            If (arg2 <> "/*-!#?%&/()") Then
                local0\Field30[$01] = arg2
            EndIf
            Select local0\Field3
                Case $02,$03,$04
                    local0\Field31[$00] = len(local0\Field30[$00])
                Case $06
                    scalemesh(local0\Field29[$00], (1.0 / (Float local0\Field6)), (1.0 / (Float local0\Field31[$01])), 1.0)
                    local0\Field7 = local0\Field31[$03]
                    local0\Field31[$00] = alphacounttext(local0\Field30[$01])
                    local0\Field31[$01] = (Int (((Float local0\Field31[$00]) * local0\Field15[$00]\Field19) * (Float local0\Field15[$00]\Field21)))
                    local2 = (Int (local0\Field15[$00]\Field19 * (Float local0\Field15[$00]\Field21)))
                    local0\Field31[$02] = (((local0\Field7 Sar $01) - (local2 Sar $01)) + local0\Field31[$01])
                    local0\Field31[$03] = local0\Field7
                    scalemesh(local0\Field29[$00], (Float local0\Field6), (Float local0\Field31[$01]), 1.0)
                    local3 = (Int local0\Field30[$00])
                    If (local3 > (local0\Field31[$00] - $01)) Then
                        local3 = (local0\Field31[$00] - $01)
                        local0\Field30[$00] = (Str local3)
                    EndIf
                Case $07
                    local0\Field31[$00] = (alphacounttext(local0\Field30[$01]) - $01)
                    local3 = (Int local0\Field30[$00])
                    If (local3 > local0\Field31[$00]) Then
                        local3 = local0\Field31[$00]
                        local0\Field30[$00] = (Str local3)
                    EndIf
                Case $08
                    local4 = (local0\Field6 Sar $01)
                    If (local0\Field7 < local0\Field6) Then
                        local4 = local0\Field7
                    EndIf
                    local0\Field31[$00] = local4
                    local5 = (Float local0\Field30[$00])
                    positionentity(local0\Field29[$00], (((Float (local0\Field6 - local0\Field31[$00])) * local5) + (Float local0\Field4)), (Float ((local0\Field5 + (local0\Field7 Sar $01)) - (local0\Field31[$00] Sar $01))), 0.0, $00)
                Case $09
                    local4 = (local0\Field7 Sar $01)
                    If (local0\Field6 < local0\Field7) Then
                        local4 = local0\Field6
                    EndIf
                    local0\Field31[$00] = local4
                    local5 = (Float local0\Field30[$00])
                    positionentity(local0\Field29[$00], (Float ((local0\Field4 + (local0\Field6 Sar $01)) - (local0\Field31[$00] Sar $01))), (((Float (local0\Field7 - local0\Field31[$00])) * local5) + (Float local0\Field5)), 0.0, $00)
                Case $0A
                    local4 = local0\Field7
                    If (local0\Field6 < local0\Field7) Then
                        local4 = local0\Field6
                    EndIf
                    local0\Field31[$00] = (Int ((Float local4) * 0.33))
                    local5 = (Float local0\Field30[$00])
                    local6 = (Float local0\Field30[$01])
                    positionentity(local0\Field29[$00], (((Float (local0\Field6 - local0\Field31[$00])) * local5) + (Float local0\Field4)), (((Float (local0\Field7 - local0\Field31[$00])) * local6) + (Float local0\Field5)), 0.0, $00)
                Case $0C
                    local0\Field33 = $00
                    local0\Field31[$00] = alphacounttext(local0\Field30[$01])
                    local0\Field31[$01] = (Int (((Float local0\Field31[$00]) * local0\Field15[$00]\Field19) * (Float local0\Field15[$00]\Field21)))
                    alphagadgetresize(local0, local0\Field6, local0\Field7)
            End Select
            alphagadgetupdate(local0, $00)
            Return $00
        EndIf
    Next
    Return $00
End Function
