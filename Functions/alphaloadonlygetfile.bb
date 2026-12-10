Function alphaloadonlygetfile$(arg0$)
    Local local0%
    Local local1$
    local0 = len(arg0)
    While (local0 >= $01)
        local1 = mid(arg0, local0, $01)
        If (local1 = "\") Then
            Return right(arg0, (len(arg0) - local0))
        EndIf
        local0 = (local0 + $FFFFFFFF)
    Wend
    Return arg0
    Return ""
End Function
