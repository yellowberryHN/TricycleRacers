Function fadeupdate%()
    Local local0#
    If (fadecomplete > $00) Then
        Return $00
    EndIf
    If (fadetimer = $00) Then
        fadetimer = millisecs()
    EndIf
    local0 = ((Float (millisecs() - fadetimer)) * 0.001)
    fadetimer = millisecs()
    If (fadedir = $00) Then
        fadecurrent = (fadecurrent - local0)
        entityalpha(fadeentity, fadecurrent)
        If (0.0 > fadecurrent) Then
            fadecurrent = 0.0
            fadecomplete = $01
            fadedelete()
        EndIf
    Else
        fadecurrent = (fadecurrent + local0)
        entityalpha(fadeentity, fadecurrent)
        If (1.0 < fadecurrent) Then
            fadecurrent = 1.0
            fadecomplete = $02
            fadedelete()
        EndIf
    EndIf
    Return $00
End Function
