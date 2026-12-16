Dialect "secure"

Include "Include/AlphaGUI.bb"

Include "Components/fade.bb"
Include "Components/screenmode.bb"

Global curmode%
Global modes%

Function setresolution%(arg0%)
    screenmodesave(arg0)
    alphasettext("resolution", (Str screenmodewidth) + " x " + (Str screenmodeheight) + " - " + (Str screenmodedepth) + "Bit")
    Return 0
End Function

Local r$
apptitle("Tricycle Racers setup..", "")
alphamousepointerhide = 0

Graphics3D(400, 300, 32, 2)
alphainit()
alphaguiload("Gfx\Setup.gui")
modes = countgfxmodes()
curmode = screenmodeload()
setresolution(curmode)
fadenew(0, 0, 0, 0)
Repeat
	Cls()
	alphagui()
	r = alphagetreleased()
	Print(r)
	Select r
		Case "prev"
			curmode = (curmode - 1)
			If (curmode < 1) Then
				curmode = modes
			EndIf
			setresolution(curmode)
		Case "next"
			curmode = (curmode + 1)
			If (curmode > modes) Then
				curmode = 1
			EndIf
			setresolution(curmode)
	End Select
	RenderWorld()
	fadeupdate()
	If (KeyDown(1) <> 0) Then
		fadenew(1, 0, 0, 0)
	EndIf
	Flip()
Until (fadecomplete = 2)

End()