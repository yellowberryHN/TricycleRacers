Function alphamenuset%(arg0$)
    Local local0.alphamenu
    For local0 = Each alphamenu
        If (local0\Field1 = arg0) Then
            If (local0\Field0\Field6 <> local0) Then
                local0\Field0\Field8 = local0\Field0\Field6
                local0\Field0\Field6 = local0
                local0\Field0\Field7 = local0
            EndIf
            Return $00
        EndIf
    Next
    Return $00
End Function
