Function poweruprepositionshadow%()
    Local local0.powerup
    Local local1%
    For local0 = Each powerup
        local1 = linepick(local0\Field0, (local0\Field1 + 20.0), local0\Field2, 0.0, ((- local0\Field1) - 20.0), 0.0, 0.0)
        If (local1 <> $00) Then
            positionentity(local0\Field8, pickedx(), (pickedy() + 0.02), pickedz(), $00)
            aligntovector(local0\Field8, pickednx(), pickedny(), pickednz(), $02, 1.0)
        EndIf
    Next
    Return $00
End Function
