Function emitterdelete%(arg0.emitter)
    Local local0.particle
    For local0 = Each particle
        If (local0\Field0 = arg0) Then
            local0\Field0\Field1 = $00
        EndIf
    Next
    Delete arg0
    Return $00
End Function
