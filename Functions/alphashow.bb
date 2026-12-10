Function alphashow%(arg0$)
    Local local0.alphagadget
    For local0 = Each alphagadget
        If (local0\Field2 = arg0) Then
            local0\Field28 = $00
            Return $00
        EndIf
    Next
    Return $00
End Function
