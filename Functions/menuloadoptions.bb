Function menuloadoptions%(arg0$)
    Local local0%
    Local local1%
    Local local2%
    local0 = openfile(arg0)
    If (local0 = $00) Then
        menudefaultoptions()
        Return $00
    EndIf
    If (readline(local0) <> "TrikeRacerOptions") Then
        menudefaultoptions()
        Return $00
    EndIf
    gamevolume = readfloat(local0)
    musicvolume = readfloat(local0)
    For local1 = $00 To $01 Step $01
        For local2 = $00 To $04 Step $01
            playerkey(local1, local2) = readint(local0)
        Next
    Next
    playercontrol($00) = readbyte(local0)
    playercontrol($01) = readbyte(local0)
    closefile(local0)
    Return $00
End Function
