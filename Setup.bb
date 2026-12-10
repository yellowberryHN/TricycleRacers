Include "Include/AlphaGUI.bb"

Global curmode%
Global fadeblue%
Global fadecamera%
Global fadecomplete%
Global fadecurrent#
Global fadedir%
Global fadeentity%
Global fadegreen%
Global fadered%
Global fadetimer%
Global modes%
Global screenmodedepth%
Global screenmodeheight%
Global screenmodemode%
Global screenmodewidth%
Global screenmodewindow%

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


Function fadeupdate%()
    Local local0#
    If (fadecomplete > $00) Then
        Return $00
    EndIf
    If (fadetimer = $00) Then
        fadetimer = millisecs()
    EndIf
    local0 = ((Float (millisecs() - fadetimer)) * 0.001)
    fadetimer = millisecs()
    If (fadedir = $00) Then
        fadecurrent = (fadecurrent - local0)
        entityalpha(fadeentity, fadecurrent)
        If (0.0 > fadecurrent) Then
            fadecurrent = 0.0
            fadecomplete = $01
            fadedelete()
        EndIf
    Else
        fadecurrent = (fadecurrent + local0)
        entityalpha(fadeentity, fadecurrent)
        If (1.0 < fadecurrent) Then
            fadecurrent = 1.0
            fadecomplete = $02
            fadedelete()
        EndIf
    EndIf
    Return $00
End Function

Function fadedelete%()
    If (fadeentity <> $00) Then
        freeentity(fadeentity)
        fadeentity = $00
    EndIf
    If (fadecamera <> $00) Then
        freeentity(fadecamera)
        fadecamera = $00
    EndIf
    Return $00
End Function

Function screenmodeload%()
    Local local0%
    Local local1%
    If (filetype("Setup.ini") = $01) Then
        local0 = openfile("Setup.ini")
        If (local0 <> $00) Then
            screenmodewidth = (Int readline(local0))
            screenmodeheight = (Int readline(local0))
            screenmodedepth = (Int readline(local0))
            screenmodewindow = (Int readline(local0))
            closefile(local0)
        Else
            screenmodewidth = $280
            screenmodeheight = $1E0
            screenmodedepth = $10
            screenmodewindow = $00
        EndIf
    Else
        screenmodewidth = $280
        screenmodeheight = $1E0
        screenmodedepth = $10
        screenmodewindow = $00
    EndIf
    If (screenmodewindow <> $01) Then
        screenmodewindow = $00
    EndIf
    modes = countgfxmodes()
    screenmodemode = $01
    For local1 = $01 To modes Step $01
        If (gfxmodewidth(local1) = screenmodewidth) Then
            If (gfxmodeheight(local1) = screenmodeheight) Then
                If (gfxmodedepth(local1) = screenmodedepth) Then
                    screenmodemode = local1
                EndIf
            EndIf
        EndIf
    Next
    screenmodesave(screenmodemode)
    Return screenmodemode
    Return $00
End Function

Function screenmodesave%(arg0%)
    Local local0%
    screenmodewidth = gfxmodewidth(arg0)
    screenmodeheight = gfxmodeheight(arg0)
    screenmodedepth = gfxmodedepth(arg0)
    local0 = writefile("Setup.ini")
    If (local0 <> $00) Then
        writeline(local0, (Str screenmodewidth))
        writeline(local0, (Str screenmodeheight))
        writeline(local0, (Str screenmodedepth))
        writeline(local0, (Str screenmodewindow))
        closefile(local0)
    EndIf
    Return $00
End Function

Function setresolution%(arg0%)
    screenmodesave(arg0)
    alphasettext("resolution", ((((((Str screenmodewidth) + " x ") + (Str screenmodeheight)) + " - ") + (Str screenmodedepth)) + "Bit"), $FFFFFFFF)
    Return $00
End Function

Local r$
apptitle("Tricycle Racers setup..", "")
alphamousepointerhide = $00
fadecomplete = $01
graphics3d($190, $12C, $20, $02)
alphainit()
alphaguiload("Gfx\Setup.gui")
modes = countgfxmodes()
curmode = screenmodeload()
setresolution(curmode)
fadenew($00, $00, $00, $00)
Repeat
	cls()
	alphagui()
	r = AlphaGetReleased($00)
	Print r
	Select r
		Case "prev"
			curmode = (curmode - $01)
			If (curmode < $01) Then
				curmode = modes
			EndIf
			setresolution(curmode)
		Case "next"
			curmode = (curmode + $01)
			If (curmode > modes) Then
				curmode = $01
			EndIf
			setresolution(curmode)
	End Select
	renderworld(1.0)
	fadeupdate()
	If (keydown($01) <> 0) Then
		fadenew($01, $00, $00, $00)
	EndIf
	flip($01)
Until (fadecomplete = $02)
end()