Function alphamove%(arg0$, arg1%, arg2%)
    Local local0.alphagadget
    For local0 = Each alphagadget
        If (local0\Field2 = arg0) Then
            alphagadgetmove(local0, arg1, arg2)
            Return $00
        EndIf
    Next
    Return $00
End Function
