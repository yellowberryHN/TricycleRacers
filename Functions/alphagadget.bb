Function alphagadget.alphagadget(arg0$)
    Local local0.alphagadget
    For local0 = Each alphagadget
        If (local0\Field2 = arg0) Then
            Return local0
        EndIf
    Next
    Return Null
End Function
