Function alphagettext$(arg0$, arg1%)
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    local0 = $00
    local1 = $00
    Repeat
        local2 = instr(arg0, "|", (local1 + $01))
        local3 = (local2 - local1)
        If (arg1 = local0) Then
            Return mid(arg0, (local1 + $01), (local3 - $01))
        EndIf
        local1 = (local1 + local3)
        local0 = (local0 + $01)
    Until (local2 = $00)
    Return ""
End Function
