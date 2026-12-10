Function bezierfindload.bezier(arg0%)
    Local local0%
    Local local1.bezier
    local0 = $01
    For local1 = Each bezier
        If (arg0 = local0) Then
            Return local1
        EndIf
        local0 = (local0 + $01)
    Next
    Return Null
    Return Null
End Function
