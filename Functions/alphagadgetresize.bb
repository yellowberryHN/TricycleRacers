Function alphagadgetresize%(arg0.alphagadget, arg1%, arg2%)
    Local local0%
    If (arg1 < $01) Then
        arg1 = $01
    EndIf
    If (arg2 < $01) Then
        arg2 = $01
    EndIf
    If (arg0\Field3 = $00) Then
        scalemesh(arg0\Field17[$00], (1.0 / (Float arg0\Field6)), (1.0 / (Float arg0\Field7)), 0.0)
        scalemesh(arg0\Field17[$00], (Float arg1), (Float arg2), 0.0)
        arg0\Field6 = arg1
        arg0\Field7 = arg2
        arg0\Field10 = arg1
        arg0\Field11 = arg2
        alphagadgetupdate(arg0, $01)
    Else
        local0 = arg0\Field3
        If (local0 = $06) Then
            arg0\Field31[$03] = arg2
        EndIf
        arg0\Field6 = arg1
        arg0\Field7 = arg2
        arg0\Field10 = arg1
        arg0\Field11 = arg2
        alphagadgetaddto(arg0)
    EndIf
    Return $00
End Function
