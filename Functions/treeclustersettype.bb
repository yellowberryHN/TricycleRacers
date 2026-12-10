Function treeclustersettype%(arg0%)
    Local local0.treecluster
    For local0 = Each treecluster
        entitytype(local0\Field4, arg0, $00)
    Next
    Return $00
End Function
