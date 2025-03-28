function show(){
    var sel=$("#dropdown").val();
    alert(sel);
}
$("select").change(show);