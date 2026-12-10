Function powerupaddto%(arg0.powerup)
    Local local0%
    arg0\Field3 = copyentity(poweruptemplate(arg0\Field4), $00)
    positionentity(arg0\Field3, arg0\Field0, arg0\Field1, arg0\Field2, $00)
    arg0\Field8 = copyentity(powerupshadow, $00)
    local0 = linepick(arg0\Field0, (arg0\Field1 + 20.0), arg0\Field2, 0.0, ((- arg0\Field1) - 20.0), 0.0, 0.0)
    If (local0 <> $00) Then
        positionentity(arg0\Field8, pickedx(), (pickedy() + 0.02), pickedz(), $00)
        aligntovector(arg0\Field8, pickednx(), pickedny(), pickednz(), $02, 1.0)
    EndIf
    arg0\Field7 = (Int rnd(100000.0, 0.0))
    Return $00
End Function
