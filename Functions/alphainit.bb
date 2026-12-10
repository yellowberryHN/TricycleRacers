Function alphainit%(arg0%, arg1%, arg2%, arg3%, arg4%, arg5%, arg6%)
    Local local0#
    If (arg5 = $00) Then
        arg5 = graphicswidth()
    EndIf
    If (arg6 = $00) Then
        arg6 = graphicsheight()
    EndIf
    If (alphacamerapivot <> $00) Then
        freeentity(alphacamerapivot)
        alphacamerapivot = $00
    EndIf
    If (alphacamera <> $00) Then
        freeentity(alphacamera)
        alphacamera = $00
    EndIf
    alphacamera = createcamera($00)
    camerarange(alphacamera, 1.0, 2.0)
    cameraclsmode(alphacamera, $00, $00)
    cameraviewport(alphacamera, arg3, arg4, arg5, arg6)
    entityorder(alphacamera, $FFFFFFFF)
    positionentity(alphacamera, (Float arg0), (Float arg1), (Float arg2), $00)
    alphacamerapivot = createpivot(alphacamera)
    positionentity(alphacamerapivot, -1.0, ((Float graphicsheight()) / (Float graphicswidth())), 1.0, $00)
    local0 = (2.0 / (Float graphicswidth()))
    scaleentity(alphacamerapivot, local0, (- local0), 1.0, $00)
    Return $00
End Function
