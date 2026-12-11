Function languagenew%(arg0$)
    Local local0%
    Local local1%
    Local local2$
    Local local3%
    local0 = openfile(arg0)
    If (local0 = $00) Then
        Return $00
    EndIf
    While (eof(local0) = $00)
        If (local1 <= $64) Then
            local2 = readline(local0)
            If (local2 <> "") Then
                If (left(local2, $01) <> ";") Then
                    If (local3 = $00) Then
                        languagetext(local1, local3) = lower(local2)
                    Else
                        languagetext(local1, local3) = local2
                        local1 = (local1 + $01)
                    EndIf
                    local3 = ($01 - local3)
                EndIf
            EndIf
        EndIf
    Wend
    Return $00
End Function
