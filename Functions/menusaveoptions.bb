Function menusaveoptions%(arg0$)
    Local local0%
    Local local1%
    Local local2%
    local0 = writefile(arg0)
    If (local0 = $00) Then
        Return $00
    EndIf
    writeline(local0, "TrikeRacerOptions")
    writefloat(local0, gamevolume)
    writefloat(local0, musicvolume)
    For local1 = $00 To $01 Step $01
        For local2 = $00 To $04 Step $01
            writeint(local0, playerkey(local1, local2))
        Next
    Next
    writebyte(local0, playercontrol($00))
    writebyte(local0, playercontrol($01))
    closefile(local0)
    Return $00
End Function
