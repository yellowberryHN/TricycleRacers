Function alphalayershow%(arg0$)
    Local local0.alphalayer
    For local0 = Each alphalayer
        If (local0\Field2 = arg0) Then
            local0\Field3 = $00
            Return $00
        EndIf
    Next
    Return $00
End Function
