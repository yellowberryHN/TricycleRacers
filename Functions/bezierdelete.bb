Function bezierdelete%(arg0.bezier)
    Local local0%
    For local0 = $00 To $03 Step $01
        If (arg0\Field3[local0] <> $00) Then
            freeentity(arg0\Field3[local0])
        EndIf
    Next
    Delete arg0
    Return $00
End Function
