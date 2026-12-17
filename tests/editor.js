const fs=require('fs'),nodes={},document={getElementById:id=>nodes[id]??={style:{},value:({layer:"clean",origin:"corner",lat:36,acc:48,brake:48,size:18,speed:24,seek:0})[id]||0,setAttribute(){}}},requestAnimationFrame=()=>{},confirm=()=>true,assert=require('assert');
document.addEventListener=()=>{};const window={addEventListener(){}},location={hash:''},MutationObserver=class{observe(){}},localStorage={getItem(){return null},setItem(){}}
eval(fs.readFileSync('web/editor.html','utf8').split('<script>')[1].split('</script>')[0]+`
selected=1;draw();let baseline=samples.map(s=>s.slice());$('cubic11').onclick();assert.equal(points[1].length,7);assert(projectOK([capture()]));
assert(samples.every((s,i)=>Math.abs(s[0]-baseline[i][0])<.00001));
assert(java(capture()).includes('.cubic('));$('copy11').onclick();let count=routes.length;$('paste11').onclick();assert.equal(routes.length,count+1);move11(active,0);assert.equal(active,0);
assert.equal(parse11("new BezierCurve(new Point(25,30),new Point(45,40),new Point(30,45),new Point(70,70))")[1].length,7);
assert.equal(parse11("new Pose2d(0,0,0).strafeToLinearHeading(new Vector2d(6,7),Math.toRadians(90))")[1][2],90);
assert.throws(()=>parse11("new Pose2d(0,0,0).turn(3)"));
$('opt11').onclick();assert(projectOK(routes));assert(exportAll().includes('.cubic('));console.log('Editor checks passed')
`);
