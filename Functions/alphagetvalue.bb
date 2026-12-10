Function alphagetvalue$(arg0$, arg1%)
    Local local0.alphagadget
    For local0 = Each alphagadget
        If (local0\Field2 = arg0) Then
            Return local0\Field30[arg1]
        EndIf
    Next
    Return ""
End Function
