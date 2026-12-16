Dialect "secure"

Type powerup
    Field Field0#
    Field Field1#
    Field Field2#
    Field Field3%
    Field Field4%
    Field Field5%
    Field Field6%
    Field Field7%
    Field Field8%
End Type

Dim poweruptemplate%($14)
Dim poweruptexture%($14)
Dim poweruptexturegui%($1E)
Dim powerupemittertype.emittertype($02)
Dim powerupname$($32)

Global powerupmax%
Global powerupselectcube%
Global powerupshadow%
Global powerupshadowtexture%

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

Function powerupcheckhit.powerup(arg0#, arg1#, arg2#, arg3#)
    Local local0#
    Local local1.powerup
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = (arg3 * arg3)
    For local1 = Each powerup
        If (local1\Field5 = $00) Then
            local2 = (local1\Field0 - arg0)
            local3 = (local1\Field1 - arg1)
            local4 = (local1\Field2 - arg2)
            local5 = (((local2 * local2) + (local3 * local3)) + (local4 * local4))
            If (local0 > local5) Then
                Return local1
            EndIf
        EndIf
    Next
    Return Null
    Return Null
End Function

Function powerupclear%()
    Local local0%
    For local0 = $00 To $14 Step $01
        If (poweruptemplate(local0) <> $00) Then
            freeentity(poweruptemplate(local0))
            poweruptemplate(local0) = $00
        EndIf
        If (poweruptexture(local0) <> $00) Then
            freetexture(poweruptexture(local0))
            poweruptexture(local0) = $00
        EndIf
        If (poweruptexturegui(local0) <> $00) Then
            freetexture(poweruptexturegui(local0))
            poweruptexturegui(local0) = $00
        EndIf
    Next
    If (powerupselectcube <> $00) Then
        freeentity(powerupselectcube)
        powerupselectcube = $00
    EndIf
    Return $00
End Function

Function powerupcollide.powerup(arg0#, arg1#, arg2#, arg3#)
    Local local0.powerup
    local0 = powerupcheckhit(arg0, arg1, arg2, arg3)
    If (local0 <> Null) Then
        hideentity(local0\Field3)
        hideentity(local0\Field8)
        local0\Field5 = $01
        local0\Field6 = (millisecs() + $7D0)
        emitternew(powerupemittertype($00), entityx(local0\Field3, $01), entityy(local0\Field3, $01), entityz(local0\Field3, $01), $1F4, $00, 0.0, 0.0, 0.0)
        Return local0
    Else
        Return Null
    EndIf
    Return Null
End Function

Function powerupdelete%(arg0.powerup)
    freeentity(arg0\Field3)
    If (arg0\Field8 <> $00) Then
        freeentity(arg0\Field8)
    EndIf
    Delete arg0
    Return $00
End Function

Function powerupdeleteall%()
    Local local0.powerup
    For local0 = Each powerup
        powerupdelete(local0)
    Next
    Return $00
End Function

Function powerupinit%()
    Local local0%
    Local local1%
    Local local2%
    powerupclear()
    local0 = readfile("Language\powernames")
    If (local0 <> $00) Then
        local1 = $00
        While (((eof(local0) = $00) And (local1 < $32)) <> 0)
            powerupname(local1) = readline(local0)
            local1 = (local1 + $01)
        Wend
        closefile(local0)
    EndIf
    powerupmax = $0E
    powerupshadow = createmesh($00)
    local2 = createsurface(powerupshadow, $00)
    addvertex(local2, -1.0, 0.0, 1.0, 0.0, 0.0, 1.0)
    addvertex(local2, 1.0, 0.0, 1.0, 1.0, 0.0, 1.0)
    addvertex(local2, -1.0, 0.0, -1.0, 0.0, 1.0, 1.0)
    addvertex(local2, 1.0, 0.0, -1.0, 1.0, 1.0, 1.0)
    addtriangle(local2, $00, $01, $03)
    addtriangle(local2, $00, $03, $02)
    scalemesh(powerupshadow, 2.0, 1.0, 2.0)
    entityalpha(powerupshadow, 0.75)
    powerupshadowtexture = loadtexture("Gfx\objectshadow.png", $03)
    entitytexture(powerupshadow, powerupshadowtexture, $00, $00)
    hideentity(powerupshadow)
    For local1 = $00 To $14 Step $01
        poweruptemplate(local1) = createsprite(poweruptemplate(local1))
        scalesprite(poweruptemplate(local1), 1.5, 1.5)
        entityalpha(poweruptemplate(local1), 1.0)
        poweruptexturegui(local1) = loadtexture((("Gfx\powerup" + (Str local1)) + ".png"), $0B)
        If (poweruptexturegui(local1) <> $00) Then
            entitytexture(poweruptemplate(local1), poweruptexturegui(local1), $00, $00)
        EndIf
        hideentity(poweruptemplate(local1))
    Next
    powerupemittertype($00) = emittertypenew($32, $02, 750.0, 750.0, $00, $00, $FF, $00, $00, $00, 1.0, -0.05, 6.5, 6.5, 0.0, 0.0, 0.0, -0.1, -0.1, -0.1, 0.1, 0.1, 0.1)
    powerupselectcube = createcube($00)
    positionmesh(powerupselectcube, 0.0, 1.0, 0.0)
    scaleentity(powerupselectcube, 2.5, 2.5, 2.5, $00)
    entityalpha(powerupselectcube, 0.2)
    entitycolor(powerupselectcube, 255.0, 255.0, 255.0)
    hideentity(powerupselectcube)
    Return $00
End Function

Function powerupnew.powerup(arg0%, arg1#, arg2#, arg3#, arg4%)
    Local local0.powerup
    If (powerupcheckhit(arg1, arg2, arg3, 2.0) <> Null) Then
        Return Null
    EndIf
    local0 = (New powerup)
    local0\Field4 = arg0
    local0\Field0 = arg1
    local0\Field1 = arg2
    local0\Field2 = arg3
    powerupaddto(local0)
    If (arg4 = $01) Then
        positionentity(powerupselectcube, local0\Field0, local0\Field1, local0\Field2, $00)
        showentity(powerupselectcube)
    EndIf
    Return local0
    Return Null
End Function

Function powerupreposition%()
    Local local0.powerup
    Local local1%
    For local0 = Each powerup
        local1 = linepick(local0\Field0, 500.0, local0\Field2, 0.0, -600.0, 0.0, 0.0)
        If (local1 <> $00) Then
            If (local1 = track) Then
                local0\Field0 = pickedx()
                local0\Field1 = pickedy()
                local0\Field2 = pickedz()
                positionentity(local0\Field3, local0\Field0, local0\Field1, local0\Field2, $00)
            Else
                powerupdelete(local0)
            EndIf
        Else
            powerupdelete(local0)
        EndIf
    Next
    Return $00
End Function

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

Function powerupselect.powerup(arg0%, arg1%, arg2%)
    Local local0%
    Local local1.powerup
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = camerapick(arg0, (Float arg1), (Float arg2))
    If (local0 <> $00) Then
        For local1 = Each powerup
            local2 = (local1\Field0 - pickedx())
            local3 = (local1\Field1 - pickedy())
            local4 = (local1\Field2 - pickedz())
            local5 = (((local2 * local2) + (local3 * local3)) + (local4 * local4))
            If (16.0 >= local5) Then
                positionentity(powerupselectcube, local1\Field0, local1\Field1, local1\Field2, $00)
                showentity(powerupselectcube)
                Return local1
            EndIf
        Next
    EndIf
    hideentity(powerupselectcube)
    Return Null
    Return Null
End Function

Function powerupupdate%()
    Local local0.powerup
    Local local1#
    For local0 = Each powerup
        local1 = (sin((((Float millisecs()) / 10.0) + (Float local0\Field7))) * 1.0)
        positionentity(local0\Field3, local0\Field0, ((3.0 + local0\Field1) + local1), local0\Field2, $00)
        If (local0\Field5 = $01) Then
            If (millisecs() > local0\Field6) Then
                local0\Field5 = $00
                showentity(local0\Field3)
                showentity(local0\Field8)
            EndIf
        EndIf
    Next
    Return $00
End Function

Function powerupuse%(arg0.player)
    If (arg0\Field29 < $01) Then
        Return $00
    EndIf
    If (arg0\Field2 = $00) Then
        If (arg0\Field30 < $02) Then
            tformvector(0.0, 0.0, 1.0, arg0\Field4, $00)
            If (0.1 > tformedy()) Then
                weaponnew(arg0\Field30, arg0)
                arg0\Field29 = (arg0\Field29 - $01)
            EndIf
        Else
            weaponnew(arg0\Field30, arg0)
            arg0\Field29 = (arg0\Field29 - $01)
        EndIf
    Else
        weaponnew(arg0\Field30, arg0)
        arg0\Field29 = (arg0\Field29 - $01)
    EndIf
    Return $00
End Function
