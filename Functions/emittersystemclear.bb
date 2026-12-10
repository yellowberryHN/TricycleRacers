Function emittersystemclear%()
    If (emittermesh <> $00) Then
        freeentity(emittermesh)
        emittermesh = $00
    EndIf
    emittersurface = $00
    particlequadcurrent = $00
    emitterdeleteall()
    Delete Each particle
    Return $00
End Function
