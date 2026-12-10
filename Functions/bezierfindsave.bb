Function bezierfindsave%(arg0.bezier)
    Local local0%
    Local local1.bezier
    local0 = $01
    For local1 = Each bezier
        If (local1 = arg0) Then
            Return local0
        EndIf
        local0 = (local0 + $01)
    Next
    Return $00
    Return $00
End Function
