Function alphagetdir$(arg0$)
    Local local0%
    Local local1$
    local0 = len(arg0)
    While (local0 >= $01)
        local1 = mid(arg0, local0, $01)
        If (local1 = "\") Then
            Return left(arg0, local0)
        EndIf
        local0 = (local0 + $FFFFFFFF)
    Wend
    Return ""
    Return ""
End Function
