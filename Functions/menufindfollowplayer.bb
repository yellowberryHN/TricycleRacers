Function menufindfollowplayer.player(arg0%)
    Local local0%
    Local local1.player
    local0 = $00
    local1 = (First player)
    While (local0 < arg0)
        local1 = (After local1)
        If (local1 = Null) Then
            local1 = (First player)
        EndIf
        local0 = (local0 + $01)
    Wend
    Return local1
    Return Null
End Function
