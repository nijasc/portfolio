<script>
    import {m} from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
</script>

<section id="hobbies" class="nav-safe">
    <Title index={5}>{m.myHobbiesHobbies()}</Title>
    <div class="flex flex-row gap-2 h-full">
        <div class="w-1/2 bg-base-200/40 p-4 flex  text-2xl flex-row rounded-box shadow border border-base-300">
            <div class="rotate-270 text-nowrap w-full h-full flex justify-center items-center text-center text-4xl">
                <span>{m.myHobbiesWhatI()}</span>
            </div>
        </div>
        <div class="flex flex-col min-h-full gap-2">
            <div class="flex flex-row gap-2 h-full">
                <div class="w-1/2 bg-base-200/40 p-4 h-full flex flex-col rounded-box shadow border border-base-300">
                    <span class="text-lg">{m.myHobbiesSpeedcubing()}</span>
                    <span>{m.myHobbiesDuringTheCoronaLockdown()}</span>
                </div>
                <div class="w-1/2 bg-base-200/40 h-full p-4 flex flex-col rounded-box shadow border border-base-300">
                    <span class="text-lg">{m.myHobbiesFamilyFriends()}</span>
                    <span>{m.myHobbiesIMAFamily()}</span>
                </div>
            </div>
            <div class="w-full bg-base-200/40 h-full p-4 flex flex-col rounded-box shadow border border-base-300">
                <span class="text-lg">{m.myHobbiesSports()}</span>
                <span>{m.myHobbiesLivingAHealthyLife()}</span>
            </div>
        </div>
    </div>
</section>
