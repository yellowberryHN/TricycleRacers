Function alphasettext%(arg0$, arg1$, arg2%)
    Local local0.alphagadget
    For local0 = Each alphagadget
        If (local0\Field2 = arg0) Then
            If (arg2 > $FFFFFFFF) Then
                local0\Field26 = arg2
            EndIf
            local0\Field25 = arg1
            alphagadgetupdate(local0, $01)
            If (arg1 = "") Then
                local0\Field21 = $00
            EndIf
            Return $00
        EndIf
    Next
    Return $00
End Function
