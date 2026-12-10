Function particlestaticnew.particle(arg0#, arg1#, arg2#, arg3#, arg4#, arg5%, arg6%, arg7%, arg8#)
    Local local0%
    Local local1.particle
    local0 = $00
    Repeat
        particlequadcurrent = (particlequadcurrent + $01)
        If (particlequadcurrent > $180) Then
            particlequadcurrent = $00
        EndIf
        local0 = (local0 + $01)
        If (local0 > $180) Then
            Return Null
        EndIf
    Until (particlequadassigned(particlequadcurrent) = $00)
    local1 = (New particle)
    local1\Field1 = particlequadcurrent
    particlequadassigned(local1\Field1) = $01
    local1\Field2 = particlequad(particlequadcurrent)
    local1\Field3 = arg0
    local1\Field4 = arg1
    local1\Field5 = arg2
    local1\Field9 = arg5
    local1\Field10 = arg6
    local1\Field11 = arg7
    local1\Field12 = arg8
    local1\Field20 = arg3
    local1\Field21 = arg4
    local1\Field13 = $00
    vertexcolor(emittersurface, local1\Field2, (Float local1\Field9), (Float local1\Field10), (Float local1\Field11), local1\Field12)
    vertexcolor(emittersurface, (local1\Field2 + $01), (Float local1\Field9), (Float local1\Field10), (Float local1\Field11), local1\Field12)
    vertexcolor(emittersurface, (local1\Field2 + $02), (Float local1\Field9), (Float local1\Field10), (Float local1\Field11), local1\Field12)
    Return local1
    Return Null
End Function
