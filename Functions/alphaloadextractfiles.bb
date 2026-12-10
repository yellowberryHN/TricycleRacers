Function alphaloadextractfiles%(arg0$, arg1$)
    Local local0%
    Local local1$
    Local local2$
    Local local3%
    Local local4%
    Local local5%
    Local local6.alphagfxfile
    Delete Each alphagfxfile
    If (filetype(arg0) <> $01) Then
        Return $00
    EndIf
    local0 = readfile(arg0)
    If (local0 = $00) Then
        Return $00
    EndIf
    While (eof(local0) = $00)
        local1 = readline(local0)
        If (local1 = "alphanewimage_!#?%&/()=") Then
            local2 = readline(local0)
            local3 = (Int readline(local0))
            local4 = writefile((local2 + arg1))
            For local5 = $01 To local3 Step $01
                writebyte(local4, readbyte(local0))
            Next
            closefile(local4)
            local6 = (New alphagfxfile)
            local6\Field0 = (local2 + arg1)
        EndIf
    Wend
    closefile(local0)
    Return $00
End Function
