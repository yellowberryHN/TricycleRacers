Dialect "secure"

Type particle
    Field Field0.emitter
    Field Field1%
    Field Field2%
    Field Field3#
    Field Field4#
    Field Field5#
    Field Field6#
    Field Field7#
    Field Field8#
    Field Field9%
    Field Field10%
    Field Field11%
    Field Field12#
    Field Field13%
    Field Field14%
    Field Field15%
    Field Field16%
    Field Field17%
    Field Field18%
    Field Field19#
    Field Field20#
    Field Field21#
End Type

Dim particlequad%($00)
Dim particlequadassigned%($00)

Global particlequadcurrent%

Function particledelete%(arg0.particle)
    particlequadassigned(arg0\Field1) = $00
    Delete arg0
    Return $00
End Function

Function particlenew.particle(arg0.emitter)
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
    local1\Field0 = arg0
    local1\Field2 = particlequad(particlequadcurrent)
    If (local1\Field0\Field1 = $00) Then
        local1\Field3 = (rnd((- local1\Field0\Field0\Field14), local1\Field0\Field0\Field14) + local1\Field0\Field2)
        local1\Field4 = (rnd((- local1\Field0\Field0\Field15), local1\Field0\Field0\Field15) + local1\Field0\Field3)
        local1\Field5 = (rnd((- local1\Field0\Field0\Field16), local1\Field0\Field0\Field16) + local1\Field0\Field4)
    Else
        tformpoint(local1\Field0\Field9, local1\Field0\Field10, local1\Field0\Field11, local1\Field0\Field1, $00)
        local1\Field3 = (rnd((- local1\Field0\Field0\Field14), local1\Field0\Field0\Field14) + tformedx())
        local1\Field4 = (rnd((- local1\Field0\Field0\Field15), local1\Field0\Field0\Field15) + tformedy())
        local1\Field5 = (rnd((- local1\Field0\Field0\Field16), local1\Field0\Field0\Field16) + tformedz())
    EndIf
    local1\Field6 = rnd(local1\Field0\Field0\Field17, local1\Field0\Field0\Field20)
    local1\Field7 = rnd(local1\Field0\Field0\Field18, local1\Field0\Field0\Field21)
    local1\Field8 = rnd(local1\Field0\Field0\Field19, local1\Field0\Field0\Field22)
    local1\Field9 = local1\Field0\Field0\Field4
    local1\Field10 = local1\Field0\Field0\Field5
    local1\Field11 = local1\Field0\Field0\Field6
    local1\Field16 = local1\Field0\Field0\Field7
    local1\Field17 = local1\Field0\Field0\Field8
    local1\Field18 = local1\Field0\Field0\Field9
    local1\Field12 = local1\Field0\Field0\Field10
    local1\Field19 = local1\Field0\Field0\Field11
    local1\Field20 = local1\Field0\Field0\Field12
    local1\Field21 = local1\Field0\Field0\Field13
    local1\Field14 = local1\Field0\Field0\Field2
    local1\Field15 = local1\Field0\Field0\Field3
    local1\Field13 = millisecs()
    Return local1
    Return Null
End Function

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
