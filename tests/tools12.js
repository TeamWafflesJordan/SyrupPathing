const fs=require('fs'),nodes={},document={getElementById:id=>nodes[id]??={style:{},value:({layer:"clean",origin:"corner",lat:36,acc:48,brake:48,size:18,speed:24,seek:0})[id]||0,setAttribute(){}}},requestAnimationFrame=()=>{},confirm=()=>true,assert=require('assert');
document.addEventListener=()=>{};const window={addEventListener(){}},location={hash:''},MutationObserver=class{observe(){}},localStorage={getItem(){return null},setItem(){}}
eval(fs.readFileSync('web/editor.html','utf8').split('<script>')[1].split('</script>')[0]+`
let r=JSON.parse(JSON.stringify(capture()));r.points=[[0,0,0],[10,0,0,3,0,7,0]];r.marks=[fresh(),fresh()];r.info.pins=[];
assert(estimate13(r)>0);
assert.equal(estimate13(null),0);
let steps=[{r,t:[0,1,0,0]},{r:null,t:[.5,0,2,1]}];
const backup={format:'SyrupRoutine1',steps,hardware:hardware12};
assert(validate13(JSON.parse(JSON.stringify(backup))));
assert(!validate13({...backup,steps:[{r,t:[null,1,'x',1]}]}));
assert(!validate13({...backup,format:'unknown'}));
assert(!validate13({...backup,hardware:[]}));
let src=compile12(steps,hardware12);assert(src.includes('.cubic(')&&src.includes('@Disabled')&&!src.includes('NAMES12'));
assert.throws(()=>compile12([...steps,steps[0]],hardware12));
assert.throws(()=>compile12([{r,t:[0,1,1,1]}],hardware12));
if(process.env.GEN)fs.writeFileSync(process.env.GEN+'/ComposedAuto.java',src)
`);
function script12(f){return fs.readFileSync('web/'+f+'.html','utf8').split('<script>')[1].split('</script>')[0]}
eval('function robot12'+script12('pilot').split('function robot12')[1].split('const profile12')[0]+`
let d={fl:'left1',fr:'right1',bl:'left2',br:'right2',pin:'pin',x:2,y:-30,revfl:'on',pod:'swing'};
let out=robot12(d);assert(out.includes('CHECKED=false')&&out.includes('Y_OFFSET_MM=-30')&&out.includes('FOUR_BAR=false'));assert.throws(()=>robot12({...d,pin:'left1'}));
let limits=motion12({speed:12,acc:24,brake:20,scale:48});assert(limits.includes('DRIVE_SCALE=48'));
if(process.env.GEN){fs.writeFileSync(process.env.GEN+'/RobotConfig.java',out);fs.writeFileSync(process.env.GEN+'/MotionLimits.java',limits)}
`);
eval('function analyse12'+script12('live').split('function analyse12')[1].split('function review12')[0]+`
let report=analyse12([[0,0,0,179,0,0,-179],[50,3,0,0,0,0,0],[100,4,0,0,0,0,0],[150,0,0,0,0,0,0],[200,0,0,12,0,0,0]]);
assert.equal(report.parts.length,2);assert.equal(report.parts[0].i,2);assert.equal(report.parts[1].i,4);
`);
console.log('Composer, Pilot, Replay checks passed')

eval('function diagnose13'+script12('live').split('function diagnose13')[1].split('let reference13')[0]+`
let d=diagnose13([[0,0,0,0,0,0,0,12],[100,2,0,0,1,0,0,11],[200,2.2,0,8,1,0,0,11]]);
assert(d.over>1&&d.turn===8&&d.tips.length>=3);
`);
