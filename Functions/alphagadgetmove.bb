Function alphagadgetmove%(arg0.alphagadget, arg1%, arg2%)
    Local local0%
    Local local2#
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8#
    Local local9#
    arg0\Field4 = arg1
    arg0\Field5 = arg2
    arg0\Field8 = arg1
    arg0\Field9 = arg2
    If (arg0\Field3 = $00) Then
        positionentity(arg0\Field17[$00], (Float arg1), (Float arg2), 0.0, $00)
        If (arg0\Field21 <> $00) Then
            positionentity(arg0\Field21, (Float arg1), (Float arg2), 0.0, $00)
        EndIf
        Return $00
    Else
        For local0 = $00 To $02 Step $01
            positionentity(arg0\Field17[local0], (Float arg1), (Float arg2), 0.0, $00)
        Next
    EndIf
    If (arg0\Field21 <> $00) Then
        positionentity(arg0\Field21, (Float arg1), (Float arg2), 0.0, $00)
    EndIf
    Select arg0\Field3
        Case $02,$03,$04
            If (arg0\Field29[$00] <> $00) Then
                positionentity(arg0\Field29[$00], (Float arg1), (Float arg2), 0.0, $00)
            EndIf
            local2 = ((Float arg0\Field15[$00]\Field20) * arg0\Field15[$00]\Field18)
            local3 = (Int (((Float arg0\Field31[$00]) * local2) - (Float arg0\Field32)))
            positionentity(arg0\Field29[$01], (Float ((arg0\Field4 + local3) - (local4 Sar $01))), ((Float (arg0\Field5 + (arg0\Field7 Sar $01))) - (((Float arg0\Field15[$00]\Field21) * arg0\Field15[$00]\Field19) / 2.0)), 0.0, $00)
        Case $06
            If (arg0\Field29[$02] <> $00) Then
                positionentity(arg0\Field29[$02], (Float arg1), (Float arg2), 0.0, $00)
            EndIf
            local5 = (Int (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
            local6 = (((arg0\Field31[$03] Sar $01) + arg2) - (local5 Sar $01))
            positionentity(arg0\Field29[$00], (Float arg1), (Float local6), 0.0, $00)
            local7 = (Int arg0\Field30[$00])
            positionentity(arg0\Field29[$01], (Float arg1), (Float ((local7 * local5) + local6)), 0.0, $00)
        Case $07
            If (arg0\Field29[$00] <> $00) Then
                positionentity(arg0\Field29[$00], (Float arg1), (Float arg2), 0.0, $00)
            EndIf
        Case $08
            local8 = (Float arg0\Field30[$00])
            positionentity(arg0\Field29[$00], (((Float (arg0\Field6 - arg0\Field31[$00])) * local8) + (Float arg1)), (Float (((arg0\Field7 Sar $01) + arg2) - (arg0\Field31[$00] Sar $01))), 0.0, $00)
        Case $09
            local8 = (Float arg0\Field30[$00])
            positionentity(arg0\Field29[$00], (Float (((arg0\Field6 Sar $01) + arg1) - (arg0\Field31[$00] Sar $01))), (((Float (arg0\Field7 - arg0\Field31[$00])) * local8) + (Float arg2)), 0.0, $00)
        Case $0A
            local8 = (Float arg0\Field30[$00])
            local9 = (Float arg0\Field30[$01])
            positionentity(arg0\Field29[$00], (((Float (arg0\Field6 - arg0\Field31[$00])) * local8) + (Float arg1)), (((Float (arg0\Field7 - arg0\Field31[$00])) * local9) + (Float arg2)), 0.0, $00)
        Case $0B
            positionentity(arg0\Field29[$00], (Float arg1), (Float arg2), 0.0, $00)
            positionentity(arg0\Field29[$01], (Float arg1), (Float arg2), 0.0, $00)
        Case $0C
            If (arg0\Field29[$01] <> $00) Then
                positionentity(arg0\Field29[$01], (Float arg1), (Float arg2), 0.0, $00)
            EndIf
            If (arg0\Field31[$02] = $00) Then
                local5 = (Int (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
                local7 = (Int arg0\Field30[$00])
                local6 = ((arg0\Field5 + (local7 * local5)) - arg0\Field33)
                positionentity(arg0\Field29[$00], (Float arg1), (Float local6), 0.0, $00)
            EndIf
            If (arg0\Field31[$03] = $01) Then
                If (arg0\Field29[$02] <> $00) Then
                    positionentity(arg0\Field29[$02], (((Float arg0\Field6) * 0.9) + (Float arg1)), (Float arg2), 0.0, $00)
                EndIf
                local6 = (Int (((Float arg0\Field33) / (Float (arg0\Field31[$01] - arg0\Field7))) * (Float ((arg0\Field7 - $01) - arg0\Field31[$04]))))
                If (arg0\Field29[$03] <> $00) Then
                    positionentity(arg0\Field29[$03], (((Float arg0\Field6) * 0.9) + (Float arg1)), (Float (arg2 + local6)), 0.0, $00)
                EndIf
            EndIf
    End Select
    Return $00
End Function
