Function alphapointer%(arg0$, arg1%, arg2#, arg3#)
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    If (alphamousepointer <> $00) Then
        freeentity(alphamousepointer)
    EndIf
    If (alphamousepointertexture <> $00) Then
        freetexture(alphamousepointertexture)
    EndIf
    local0 = loadimage(arg0)
    If (local0 = $00) Then
        Return $00
    EndIf
    local1 = imagewidth(local0)
    local2 = imageheight(local0)
    freeimage(local0)
    alphamousepointer = createmesh(alphacamerapivot)
    local3 = createsurface(alphamousepointer, $00)
    local4 = addvertex(local3, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0)
    local5 = addvertex(local3, 1.0, 0.0, 0.0, 1.0, 0.0, 1.0)
    local6 = addvertex(local3, 0.0, 1.0, 0.0, 0.0, 1.0, 1.0)
    local7 = addvertex(local3, 1.0, 1.0, 0.0, 1.0, 1.0, 1.0)
    addtriangle(local3, local4, local5, local6)
    addtriangle(local3, local5, local7, local6)
    entityfx(alphamousepointer, $0D)
    arg2 = ((Float graphicswidth()) / 640.0)
    arg3 = ((Float graphicsheight()) / 480.0)
    scalemesh(alphamousepointer, ((Float local1) * arg2), ((Float local2) * arg3), 1.0)
    alphamousepointertexture = loadtexture(arg0, arg1)
    entitytexture(alphamousepointer, alphamousepointertexture, $00, $00)
    alphagadgetupdateorder($FFFFFFFE)
    alphamousepointerhide = $00
    Return $00
End Function
