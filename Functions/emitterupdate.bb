Function emitterupdate%()
    Local local0.emitter
    Local local1%
    Local local2.particle
    For local0 = Each emitter
        If (local0\Field8 = $00) Then
            If (millisecs() > local0\Field7) Then
                local0\Field7 = (millisecs() + local0\Field0\Field0)
                For local1 = $01 To local0\Field0\Field1 Step $01
                    particlenew(local0)
                Next
            EndIf
            If (local0\Field5 > $00) Then
                If (millisecs() > local0\Field6) Then
                    emitterdelete(local0)
                EndIf
            EndIf
        EndIf
    Next
    For local2 = Each particle
        If (local2\Field13 > $00) Then
            If (millisecs() < (local2\Field13 + (Int rnd((Float local2\Field14), (Float local2\Field15))))) Then
                local2\Field3 = (local2\Field3 + local2\Field6)
                local2\Field4 = (local2\Field4 + local2\Field7)
                local2\Field5 = (local2\Field5 + local2\Field8)
                local2\Field9 = (local2\Field9 + local2\Field16)
                local2\Field10 = (local2\Field10 + local2\Field17)
                local2\Field11 = (local2\Field11 + local2\Field18)
                local2\Field12 = (local2\Field12 + local2\Field19)
                vertexcolor(emittersurface, local2\Field2, (Float local2\Field9), (Float local2\Field10), (Float local2\Field11), local2\Field12)
                vertexcolor(emittersurface, (local2\Field2 + $01), (Float local2\Field9), (Float local2\Field10), (Float local2\Field11), local2\Field12)
                vertexcolor(emittersurface, (local2\Field2 + $02), (Float local2\Field9), (Float local2\Field10), (Float local2\Field11), local2\Field12)
                If (0.0 >= local2\Field12) Then
                    vertexcoords(emittersurface, local2\Field2, 0.0, -50000.0, 0.0)
                    vertexcoords(emittersurface, (local2\Field2 + $01), 0.0, -50000.0, 0.0)
                    vertexcoords(emittersurface, (local2\Field2 + $02), 0.0, -50000.0, 0.0)
                    vertexcolor(emittersurface, local2\Field2, 0.0, 0.0, 0.0, 0.0)
                    vertexcolor(emittersurface, (local2\Field2 + $01), 0.0, 0.0, 0.0, 0.0)
                    vertexcolor(emittersurface, (local2\Field2 + $02), 0.0, 0.0, 0.0, 0.0)
                    particlequadassigned(local2\Field1) = $00
                    Delete local2
                EndIf
            Else
                vertexcoords(emittersurface, local2\Field2, 0.0, -50000.0, 0.0)
                vertexcoords(emittersurface, (local2\Field2 + $01), 0.0, -50000.0, 0.0)
                vertexcoords(emittersurface, (local2\Field2 + $02), 0.0, -50000.0, 0.0)
                vertexcolor(emittersurface, local2\Field2, 0.0, 0.0, 0.0, 0.0)
                vertexcolor(emittersurface, (local2\Field2 + $01), 0.0, 0.0, 0.0, 0.0)
                vertexcolor(emittersurface, (local2\Field2 + $02), 0.0, 0.0, 0.0, 0.0)
                particlequadassigned(local2\Field1) = $00
                Delete local2
            EndIf
        EndIf
    Next
    Return $00
End Function
