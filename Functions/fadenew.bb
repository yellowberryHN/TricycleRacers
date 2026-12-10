Function fadenew%(arg0%, arg1%, arg2%, arg3%)
    Local local0%
    If (fadecomplete = $00) Then
        Return $00
    EndIf
    fadecomplete = $00
    fadedelete()
    fadecamera = createcamera($00)
    cameraclsmode(fadecamera, $00, $01)
    camerarange(fadecamera, 1.0, 2.0)
    entityorder(fadecamera, $FFFFFC18)
    positionentity(fadecamera, 4096.0, 4096.0, 4096.0, $00)
    fadeentity = createmesh($00)
    local0 = createsurface(fadeentity, $00)
    addvertex(local0, -1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
    addvertex(local0, 1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
    addvertex(local0, -1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
    addvertex(local0, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
    addtriangle(local0, $00, $02, $03)
    addtriangle(local0, $00, $03, $01)
    entitycolor(fadeentity, (Float arg1), (Float arg2), (Float arg3))
    positionentity(fadeentity, 4096.0, 4096.0, 4097.0, $00)
    If (arg0 = fadedir) Then
        If (arg0 = $00) Then
            fadecurrent = 1.0
        Else
            fadecurrent = 0.0
        EndIf
    EndIf
    entityalpha(fadeentity, fadecurrent)
    fadedir = arg0
    fadetimer = millisecs()
    Return $00
End Function
