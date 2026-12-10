Function playerrandomname$(arg0$)
    Local local0%
    Local local1%
    Local local2$
    Local local3%
    Local local4$
    local0 = $00
    local1 = openfile(arg0)
    While (eof(local1) = $00)
        local2 = readline(local1)
        local0 = (local0 + $01)
    Wend
    closefile(local1)
    local3 = (Int rnd(1.0, (Float local0)))
    local0 = $00
    local1 = openfile(arg0)
    While (eof(local1) = $00)
        local2 = readline(local1)
        local0 = (local0 + $01)
        If (local0 = local3) Then
            local4 = local2
            Exit
        EndIf
    Wend
    closefile(local1)
    Return local4
    Return ""
End Function
